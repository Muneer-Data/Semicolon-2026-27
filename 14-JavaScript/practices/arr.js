const { count } = require("node:console");

let number = [1, 2, 3, 4, 5];
for (let index = 0; index < number.length; index++) {
    number[index] = number[index] * 2;
}
console.log(number);


console.log("\n" + "Bellow is task 2 code that take user input and multiply it by 2 until the user types 'q' or 'Q'." + "\n");


const prompt = require("prompt-sync")();
let numbers = []
for (let index = 0; index >= 0; index++) {
    let userInput = prompt("Enter a number: ");
    if (userInput === "q" || userInput === "Q") {
        break;   
    }
    numbers[index] = userInput * 2;
}
console.log("---The Multiple of The Collected Array---")
console.log(numbers);

console.log("---------- MEAN ----------")
let sum = 0;
for (index = 0; index < numbers.length; index++) {
    sum += numbers[index];
}
let mean = sum / numbers.length;
console.log("Mean:   ", mean);

console.log("---------- MEDIAN ----------")

let median;

if (numbers.length % 2 === 1) {
    median = numbers[(numbers.length - 1) / 2];
}
console.log("Median: ", median)





