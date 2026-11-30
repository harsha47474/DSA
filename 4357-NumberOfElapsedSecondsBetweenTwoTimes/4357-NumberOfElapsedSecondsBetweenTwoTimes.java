// Last updated: 11/30/2026, 7:08:10 PM
class Solution { 
    public int secondsBetweenTimes(String startTime, String endTime) { 
        int elapsedTime = 0; 
        int carry = 0; 
        
        // 1. Fixed string parsing with Integer.parseInt and corrected indices
        int secondsOfStartTime = Integer.parseInt(startTime.substring(6, 8)); 
        int secondsOfEndTime = Integer.parseInt(endTime.substring(6, 8)); 
        int minutesOfStartTime = Integer.parseInt(startTime.substring(3, 5)); 
        int minutesOfEndTime = Integer.parseInt(endTime.substring(3, 5)); 
        int hoursOfStartTime = Integer.parseInt(startTime.substring(0, 2)); 
        int hoursOfEndTime = Integer.parseInt(endTime.substring(0, 2)); 

        // 2. Seconds Calculation
        if (secondsOfEndTime < secondsOfStartTime) { 
            elapsedTime += (secondsOfEndTime) + (60 - secondsOfStartTime); 
            carry = 1; 
        } else { 
            elapsedTime += secondsOfEndTime - secondsOfStartTime; 
            carry = 0; // Reset carry if no borrow needed
        } 

        // 3. Minutes Calculation
        if (minutesOfEndTime - carry < minutesOfStartTime) { 
            elapsedTime += ((minutesOfEndTime) + (60 - minutesOfStartTime) - carry) * 60; 
            carry = 1; 
        } else { 
            elapsedTime += (minutesOfEndTime - minutesOfStartTime - carry) * 60; 
            carry = 0; 
        } 

        // 4. Hours Calculation (Handles next-day rollover if hoursOfEndTime < hoursOfStartTime)
        if (hoursOfEndTime - carry < hoursOfStartTime) { 
            elapsedTime += ((hoursOfEndTime) + (24 - hoursOfStartTime) - carry) * 60 * 60; 
        } else { 
            elapsedTime += (hoursOfEndTime - hoursOfStartTime - carry) * 60 * 60; 
        } 

        return elapsedTime;
    } 
}
