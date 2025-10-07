package projectilesimulator;

import java.util.Locale;
import java.util.Scanner;

public class ProjectileSimulator {

    public static final double G = 9.81; // m/s^2

    public static class Projectile {
        private final double u;
        private final double angleDeg;
        private final double angleRad;

        public Projectile(double u, double angleDeg) {
            this.u = u;
            this.angleDeg = angleDeg;
            this.angleRad = Math.toRadians(angleDeg);
        }

        public double timeOfFlight() {
            return 2.0 * u * Math.sin(angleRad) / G;
        }

        public double maxHeight() {
            double s = Math.sin(angleRad);
            return (u * u * s * s) / (2.0 * G);
        }

        public double range() {
            return (u * u * Math.sin(2.0 * angleRad)) / G;
        }

        public double[][] trajectoryPoints(int numSteps) {
            if (numSteps < 1) numSteps = 10;
            double T = timeOfFlight();
            double dt = T / numSteps;
            double ux = u * Math.cos(angleRad);
            double uy = u * Math.sin(angleRad);
            double[][] pts = new double[numSteps + 1][3];
            for (int i = 0; i <= numSteps; i++) {
                double t = i * dt;
                double x = ux * t;
                double y = uy * t - 0.5 * G * t * t;
                if (y < 0) y = 0;
                pts[i][0] = t;
                pts[i][1] = x;
                pts[i][2] = y;
            }
            return pts;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        System.out.println("=== Projectile Trajectory Simulator (no air resistance) ===");
        try {
            System.out.print("Enter initial velocity u (m/s): ");
            double u = sc.nextDouble();

            System.out.print("Enter launch angle theta (degrees): ");
            double angle = sc.nextDouble();

            if (u <= 0) {
                System.out.println("Error: initial velocity must be > 0.");
                return;
            }
            if (angle < 0 || angle > 90) {
                System.out.println("Warning: typical launch angles are between 0 and 90 degrees.");
            }

            Projectile p = new Projectile(u, angle);

            double T = p.timeOfFlight();
            double H = p.maxHeight();
            double R = p.range();

            System.out.println();
            System.out.println("Results (formatted to 3 decimal places):");
            System.out.printf(" - Time of flight (T)   : %.3f s%n", T);
            System.out.printf(" - Maximum height (H)   : %.3f m%n", H);
            System.out.printf(" - Horizontal range (R) : %.3f m%n", R);

            System.out.println();
            System.out.print("Show trajectory table? (y/n): ");
            String show = sc.next().trim().toLowerCase();
            if (show.startsWith("y")) {
                int steps = 20;
                double[][] pts = p.trajectoryPoints(steps);
                System.out.println();
                System.out.printf("%8s %12s %12s%n", "t (s)", "x (m)", "y (m)");
                System.out.println("----------------------------------------");
                for (double[] row : pts) {
                    System.out.printf("%8.3f %12.3f %12.3f%n", row[0], row[1], row[2]);
                }
            }
        } catch (Exception ex) {
            System.out.println("Input error: please enter valid numeric values.");
        } finally {
            sc.close();
        }
    }
}


