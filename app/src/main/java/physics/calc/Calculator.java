package physics.calc;


public class Calculator {
    private double xVelocity;
    private double yVelocityOrigin;
    private double yVelocityFinal;
    private double ballVelocity;
    private double endAngle;
    private double startAngle;
    private double distance;
    private double height;
    private double maxHeight;
    private double time;
    private double RPMToBallSpeed;
    private final double gravity = -9.8;


    public class Result {
        double Velocity;
        double RPM;
        double hoodAngle;
        double finalAngle;
        double time;
    }

    public Result calculateWithEndAngle(double inputDistance, double inputHeight, double inputangle, Result result) {
        height = inputHeight;
        distance = inputDistance;
        endAngle = Math.toRadians(inputangle);

        time = Math.sqrt((-2*(height-distance*Math.tan(endAngle)))/gravity);
        yVelocityOrigin = (distance*Math.tan(endAngle))/time - gravity*time;
        yVelocityFinal = (distance*Math.tan(endAngle))/time;
        xVelocity = distance/time;
        startAngle = Math.atan(yVelocityOrigin/xVelocity);
        ballVelocity = Math.sqrt(yVelocityOrigin*yVelocityOrigin+xVelocity*xVelocity);

        result.Velocity = ballVelocity;
        result.finalAngle = Math.toDegrees(endAngle);
        result.hoodAngle = Math.toDegrees(startAngle);
        result.time = time;
        result.RPM = (ballVelocity+3.01179900038)/0.00558368014632;


        return result;
    }

    public Result calculateWithGoalHeight(double inputDistance, double inputHeight, double inputMaxHeight, Result result){
        height = inputHeight;
        distance = inputDistance;
        maxHeight = inputMaxHeight;
        double partA;
        double partB;
        double partC;
        
        yVelocityOrigin = Math.sqrt(-2*gravity*maxHeight);
        partA = (0.5*gravity);
        partB = yVelocityOrigin;
        partC = -height;
        time = (-partB-Math.sqrt((partB*partB)-4*partA*partC))/(2*partA);

        xVelocity = distance/time;
        yVelocityFinal = yVelocityOrigin + time*gravity;
        endAngle = Math.atan(yVelocityFinal/xVelocity);
        startAngle = Math.atan(yVelocityOrigin/xVelocity);
        ballVelocity = Math.sqrt(yVelocityOrigin*yVelocityOrigin+xVelocity*xVelocity);

        result.Velocity = ballVelocity;
        result.finalAngle = Math.toDegrees(endAngle);
        result.hoodAngle = Math.toDegrees(startAngle);
        result.time = time;
        result.RPM = (ballVelocity+3.01179900038)/0.00558368014632;

        return result;
    }
    
}

