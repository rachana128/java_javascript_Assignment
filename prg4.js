function findDuplicates(arr) {
    let freq = {};
    let duplicates = [];

    for (let num of arr) {
        freq[num] = (freq[num] || 0) + 1;
    }

    for (let key in freq) {
        if (freq[key] > 1) {
            duplicates.push(Number(key));
        }
    }

    return duplicates;
}

console.log(findDuplicates([1, 2, 3, 2, 4, 5, 1, 6, 3])); 
// Output: [1, 2, 3]