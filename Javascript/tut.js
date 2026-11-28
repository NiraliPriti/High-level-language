
function counter() {
  let c = 0;
  return () => ++c;
}
const inc = counter();
//inc 
console.log(counter()());
console.log(counter()())
console.log(inc())
console.log(inc())

// const sum = (...nums) => nums.reduce((x, y) => x + y, 0);

console.log(a);
var a
//java script hoisting before where function and datatype declaration comes before code starts to execute.

// console.log(b);
// let b
const sum = (...nums) => nums.reduce((x, y) => x + y, 0);
console.log(sum(123));
