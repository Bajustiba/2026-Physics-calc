package physics.calc;

public class Calculator {
    private double xVelocity;
    private double yVelocityOrigin;
    private double yVelocityFinal;
    private double initialAngle;
    private double endAngle;
    private double startAngle;
    private double distance;
    private double height;
    private double maxHeight;
    private double time;
    private final double gravity = 9.8;


    public class Result {
        double Velocity;
        double hoodAngle;
        double time;
    }

    public Result calculate(double inputDistance, double inputHeight, double inputangle, Result result) {
        height = inputHeight;
        distance = inputDistance;
        endAngle = Math.toRadians(inputangle);

        time = Math.sqrt((-2*(height-distance*Math.tan(endAngle)))/gravity);
        yVelocityOrigin = (distance*Math.tan(endAngle))/time - gravity*time;
        yVelocityFinal = (distance*Math.tan(endAngle))/time;
        xVelocity = yVelocityFinal/Math.tan(endAngle);
        startAngle = Math.atan(yVelocityOrigin/xVelocity);

        result.Velocity = Math.sqrt(yVelocityOrigin*yVelocityOrigin+xVelocity+xVelocity);
        result.hoodAngle = Math.toDegrees(startAngle);
        result.time = time;


        return result;
    }
    
}

