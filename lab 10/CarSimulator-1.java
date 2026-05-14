
/**
 * Write a description of class CarSimulator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CarSimulator
{

    public static enum GearShift { P, N, D, ONE, TWO, THREE, R };
    public String checkDoors(int leftDashSwitch, int rightDashSwitch,
    int childLock, int masterUnlock, int leftInside, 
    int rightInside, int leftOutside, int rightOutside, GearShift gear){
        boolean leftOpen = false; //assume closed. prove its open
        boolean rightOpen = false;
        String x = "both closed";
        if(gear == GearShift.P){//car must be in park
            if(masterUnlock == 1){//masterunlock must be activated
                if(childLock == 1){//child lock will stop left and right inside switches not work
                    if(leftInside == 1){//when child lock is on, other switches matter more
                        if(leftOutside == 1){//outside latch activated
                            leftOpen = true;
                        }
                        if(leftDashSwitch == 1){//dash switch activated
                            leftOpen = true;
                        }

                    }
                    else if(leftInside == 0){//when child lock is on, other switches matter more
                        if(leftOutside == 1){//outside latch activated
                            leftOpen = true;
                        }
                        if(leftDashSwitch == 1){//dash switch activated
                            leftOpen = true;
                        }

                    }

                    if(rightInside == 1){//when child lock is on, other switches matter more
                        if(rightOutside == 1){//outside latch activated
                            rightOpen = true;
                        }
                        if(rightDashSwitch == 1){//dash switch activated
                            rightOpen = true;
                        }

                    }
                    else if(rightInside == 0){//when child lock is on, other switches matter more
                        if(rightOutside == 1){//outside latch activated
                            rightOpen = true;
                        }
                        if(leftDashSwitch == 1){//dash switch activated
                            rightOpen = true;
                        }

                    }

                }
                else if(childLock == 0){
                    if(leftDashSwitch == 1){
                        leftOpen = true;
                    }
                    if(rightDashSwitch == 1){
                        rightOpen = true;
                    }
                    if(leftInside == 1){
                        leftOpen = true;
                    }
                    if(rightInside == 1){
                        rightOpen = true;
                    }
                    if(leftOutside == 1){
                        leftOpen = true;
                    }
                    if(rightOutside == 1){
                        rightOpen = true;
                    }
                }
            }
            else{//if master unlock is deactivated the doors will not open
                leftOpen = false;
                rightOpen = false;
            }
        }
        else{//if not in park, doors will not open
            leftOpen = false;
            rightOpen = false;
        }
        //gathering the boolean values from nested branches to decide if the doors are opened or closed
        if(leftOpen == false){
            if(rightOpen == false){
                x = "both doors closed";
            }
            else if(rightOpen == true){
                x = "right door open";
            }
        } 
        else if(leftOpen == true){
            if(rightOpen == false){
                x = "left door open";
            }
            else if(rightOpen == true){
                x = "both doors open";
            }

        }

        return x;
    }

}
