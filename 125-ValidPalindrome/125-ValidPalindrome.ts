// Last updated: 12/4/2026, 7:58:15 PM
function isPalindrome(s: string): boolean {
    const cleanString: string = s.toLowerCase().replaceAll(/[^a-z0-9]/g, "");
    let left: number = 0;
    let right: number = cleanString.length - 1;
    
    while(left <= right){
        if(cleanString[left] !== cleanString[right]){
            return false;
        }
        left++;
        right--;
    }

    return true;
};