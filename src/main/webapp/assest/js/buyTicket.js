var trains = document.querySelectorAll(".train-item-js");
var lengthTrains = trains.length;

// XỬ LÝ SỰ KIỆN ĐỔI MÀU CỦA TÀU
trains.forEach(function (train) {
  train.addEventListener("click", function (train) {
    trains.forEach(function (otherTrain) {
      otherTrain.classList.remove("blue");
    });

    this.classList.add("blue");
    //   console.log(this)
  });

  train.addEventListener("mouseover", function () {
    circles = train.querySelector(".circle-js").querySelectorAll("div");
    for (var i = 0; i < circles.length; i++) {
      circles[i].classList.add("yellow");
    }
    train.querySelector("p").classList.add("yellow");
  });

  train.addEventListener("mouseout", function () {
    circles = train.querySelector(".circle-js").querySelectorAll("div");
    for (var i = 0; i < circles.length; i++) {
      circles[i].classList.remove("yellow");
    }
    train.querySelector("p").classList.remove("yellow");
  });
});

// XỬ LÝ SỰ KIỆN ĐỔI MÀU CỦA TOA TÀU
var trainCarriages = document.querySelectorAll(".train-carriage-js");

trainCarriages.forEach(function (trainCarriage) {
  trainCarriage.addEventListener("click", function (trainCarriage) {
    trainCarriages.forEach(function (otherTrain) {
      otherTrain.classList.remove("green");
    });

    this.classList.add("green");
    //   console.log(this)
  });
});

//số lượng ghế 

