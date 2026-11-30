// Last updated: 11/30/2026, 7:09:11 PM
function finalString(s: string): string {
    let result: string = "";

    for (const c of s) {
        if (c === 'i') {
            result = result.split('').reverse().join('');
        } else {
            result += c;
        }
    }

    return result;
}