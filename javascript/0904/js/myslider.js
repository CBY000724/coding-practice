window.onload = function () {
    var sliderImgs = document.getElementById("mySlider").getAttribute("data-imgList");
    // "['../img/1.jpg', '../img/2.jpg', '../img/3.jpg']""
    //eval 문자열을 실제 javascript코드로 만든다.
    sliderImgs = eval(sliderImgs);
    console.log(sliderImgs);
    console.log(sliderImgs[0]);

    var mySlider = document.getElementById("holder");
    var index = 0;

    document.getElementById("prev").addEventListener("click", function (event) {
        event.preventDefault(); //기본이벤트를 막는다
        //alert("prev");
        if (index == 0) {
            index = sliderImgs.length;
        }
        index = index - 1;
        mySlider.src = sliderImgs[index];
    })
    document.getElementById("next").addEventListener("click", function (event) {
        event.preventDefault(); //기본이벤트를 막는다
        index = index + 1;
        index = index % 3;
        mySlider.src = sliderImgs[index];
        //alert("next");
    })
}