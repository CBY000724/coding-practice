function hello(name){
    console.log(name+"님 안녕하세요");
}
hello("홍길동");

const greeting = function(name){
    return `${name}님, 반갑습니다.`;
};
console.log(greeting("김철수"));

(function(a, b){
    console.log(`두 수의 합: ${a + b}`);
})(100, 200);