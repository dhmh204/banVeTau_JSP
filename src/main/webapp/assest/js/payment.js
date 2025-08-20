var total = 0;
var priceString = document.getElementsByClassName("price-js")
var totalMoney = document.getElementById("totalMoney-js")
console.log(priceString)

for(value of priceString){
    var priceS = value.innerHTML
    var cleanedAmountString = priceS.replace(/[^0-9.-]+/g,"");
    // Chuyển đổi chuỗi thành kiểu float
    var amountFloat = parseFloat(cleanedAmountString);
    total+=amountFloat;
   
}

var formattedAmount = new Intl.NumberFormat('vi-VN', { style: 'currency', currency: 'VND' }).format(total);
formattedAmount = formattedAmount.replace(/\D/g, '').replace(/\B(?=(\d{3})+(?!\d))/g, ",") + "VNĐ"; // Loại bỏ tất cả các ký tự không phải là số, thêm dấu phẩy hàng nghìn và thêm ' VNĐ' vào cuối
totalMoney.innerHTML = "Tổng tiền: " + formattedAmount;

function checkEmail() {
			error = document.querySelector(".error-email");
			email = document.getElementById("Email").value;
			retypeEmail = document.getElementById("retypeEmail").value;
			if (email != retypeEmail) {
				error.innerHTML = "Email không khớp";
			} else
				error.innerHTML = "";
		}