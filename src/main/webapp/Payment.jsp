<%@page import="java.text.SimpleDateFormat"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<link rel="stylesheet" href="./assest/css/common.css" />
<title>Tổng công ty đường sắt Việt Nam</title>
<script src="./assest/js/index.js"></script>
<link rel="stylesheet" href="./assest/css/payment.css" />
<link rel="icon" type="image/x-icon" href="./assest/img/logoTitle.jpg" />

<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"
	integrity="sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz"
	crossorigin="anonymous"></script>
<link rel="stylesheet"
	href="./assest/font/fontawesome-free-6.5.2-web/css/all.min.css" />
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH"
	crossorigin="anonymous" />

</head>
<%
String Name = session.getAttribute("Name") + "";
Name = (Name.equals("null")) ? "" : Name;

String CitizenID = session.getAttribute("CitizenID") + "";
CitizenID = (CitizenID.equals("null")) ? "" : CitizenID;

String PhoneNumber = session.getAttribute("PhoneNumber") + "";
PhoneNumber = (PhoneNumber.equals("null")) ? "" : PhoneNumber;

String Address = session.getAttribute("Address") + "";
Address = (Address.equals("null")) ? "" : Address;

String Email = session.getAttribute("Email") + "";
Email = (Email.equals("null")) ? "" : Email;

String Payment = request.getAttribute("Payment") + "";
Payment = (Payment.equals("null")) ? "" : Payment;

String retypeEmail = request.getAttribute("retypeEmail") + "";
retypeEmail = (retypeEmail.equals("null")) ? "" : retypeEmail;

String e_Email = request.getAttribute("e_Email") + "";
e_Email = (e_Email.equals("null")) ? "" : e_Email;

String e_PhoneNumber = request.getAttribute("e_PhoneNumber") + "";
e_PhoneNumber = (e_PhoneNumber.equals("null")) ? "" : e_PhoneNumber;

String e_CitizenID = request.getAttribute("e_CitizenID") + "";
e_CitizenID = (e_CitizenID.equals("null")) ? "" : e_CitizenID;

String[] informations = (String[]) session.getAttribute("information");

String[] prices = (String[]) session.getAttribute("priceString");

java.util.Date currentDate = new java.util.Date();
SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
String formattedDate = dateFormat.format(currentDate);
String[] arr = formattedDate.split("/");
String year = arr[2];
String month = arr[1];
String day = arr[0];
int dayOfWeek = currentDate.getDay();
String[] weekdays = new String[] { "Chủ Nhật", "Thứ Hai", "Thứ Ba", "Thứ Tư", "Thứ Năm", "Thứ Sáu", "Thứ Bảy" };
String dayOfWeekName = weekdays[dayOfWeek];

String date = dayOfWeekName + ", ngày " + day + ", tháng " + month + ", năm " + year;
String dateMin = year + "-" + month + "-" + day;

String TimeDep = (String) session.getAttribute("TimeDepart");
%>
<body>

	<script src="./assest/js/index.js"></script>
    <!-- start header  -->
    <div id="header">
      <div class="center">
        <div class="header-img-logo">
          <img
            src=".//assest/img/LOGO_n.png"
            alt="Logo công ty đường sắt Việt Nam"
          />
        </div>
        <div class="header-date"><%=date %></div>
        <div class="clear"></div>
      </div>
    </div>
    <!-- end header-->
    <!-- start nav -->
    <nav id="navbar">
      <ul class="center">
        <li>
          <a href="./index.jsp"><i class="fa-solid fa-house home-icon"></i></a>
        </li>
        <li>|</li>
        <li><a href="./index.jsp">Tìm vé</a></li>
        <li>|</li>
        <li><a href="./searchTicket.jsp">Thông tin đặt chỗ</a></li>
        <li>|</li>
        <li><a href="./Canceled.jsp">Trả vé</a></li>
        <li>|</li>
        <li>
          <a href="https://k.vnticketonline.vn/#/thongtinhanhtrinh/gadi"
            >Giờ tàu - giờ vé</a
          >
        </li>
        <li>|</li>
        <li><a href="./regulations.jsp">Các quy định</a></li>
        <li>|</li>
        <li><a href="./instruction.jsp">Hướng dẫn</a></li>
        <li>|</li>
        <li><a href="./contact.jsp">Liên hệ</a></li>
      </ul>
    </nav>
    <!-- end nav -->
	<div id="content">
		<div class="container flex">
			<div class="img-left">
				<img src="./assest/img/dsvn1.jpg" alt="Ảnh khuyến cáo" />
			</div>
			<!-- start center -->
			<div class="center">
				<div class="lable">THÔNG TIN GIỎ VÉ</div>
				<div class="table mb-5">
					<table class="table ">
						<thead>
							<tr>
								<th scope="col">Thông tin đặt chỗ</th>
								<th scope="col">Giá Vé</th>
							</tr>
						</thead>
						<tbody>
							<%
							for (int i = 0; i < informations.length; i++) {
							%>
							<!-- có bao nhiêu thẻ input thì có bấy nhiêu dòng  -->
							<tr>
								<td class="information-ticket size14" scope="row"><%=informations[i]%></td>
								<%
								String[] arrStrings = prices[i].split(" ");
								%>
								<td class=" price-js size14 text-right"><%=arrStrings[2]%></td>
							</tr>
							<%
							}
							%>
						</tbody>
					</table>
					<div id="totalMoney-js" class="right red weight-600"></div>
				</div>
				<hr>
				<div class="information-details">
					<h6 class="red mb-2">Thông tin người đặt vé</h6>
					<div class="color-blue  weight-600 mb-4">Quý khách vui lòng
						điền đẩy đủ và chính xác các thông tin về người mua vé dưới đây.
						Các thông tin này sẽ được sử dụng để xác minh người mua vé và lấy
						vé tại ga trước khi lên tàu theo đúng các quy định của Tổng công
						ty Đường sắt Việt Nam.</div>
					<form class="row" id="form-infomation-customer" action="do-confirm">
						<div class=" col-6">
							<label for="Name">Họ tên khách hàng<span class="required">*</span></label>
							<input id="Name" name="Name" placeholder="Thông tin hành khách"
								class="form-control" required="required" value="<%=Name%>">
							<div class="error"></div>
							<label for="CitizenID">Số giấy tờ<span class="required">*</span></label>
							<input id="CitizenID" name="CitizenID" placeholder="CMND/CCCD"
								value="<%=CitizenID%>" class="form-control" required="required">
							<div class="error"><%=e_CitizenID%></div>
							<label for="PhoneNumber">Số điện thoai <span
								class="required">*</span></label> <input class="form-control"
								name="PhoneNumber" type="tel" id="PhoneNumber" required
								placeholder="Số điện thoại" value="<%=PhoneNumber%>"
								required="required">
							<div class="error"><%=e_PhoneNumber%></div>
						</div>
						<div class="col-6">
							<label for="Address">Địa chỉ khách hàng </label> <input
								class="form-control" placeholder="Địa chỉ khách hàng"
								name="Address" type="text" id="Address" value="<%=Address%>">
							<label for="Email">Email <span class="required">*</span></label>
							<input class="form-control" placeholder="Email" name="Email"
								id="Email" required type="email" onkeyup="checkEmail()"
								value="<%=Email%>">
							<div class="error-email error"><%=e_Email%></div>
							<!-- 2 email phải trùng nhau -->
							<label for="Address">Xác nhận email <span
								class="required">*</span></label> <input placeholder="Xác nhận email"
								class="form-control" name="retypeEmail" id="retypeEmail"
								onkeyup="checkEmail()" value="<%=retypeEmail%>">
						</div>
						<hr class="mt-5">
						<h6 class="red mb-3">Phương thức thanh toán</h6>
						<fieldset class="form-group">
							<div class="row">
								<div class="col-sm-10">
									<div class="form-check  mb-2">
										<div class="flex">
											<input class="form-check-input" type="radio" name="Payment"
												id="PayWithCash" value="PayWithCash" checked> <img
												alt="" src="./assest/img/logo-dvtt-PayLater.png"> <label
												class="form-check-label color-blue weight-600"
												for="PayWithCash"> Thanh toán trả sau bằng tiền mặt
											</label>
										</div>
									</div>
									<div class="form-check  mb-2">
										<div class="flex">
											<input class="form-check-input" type="radio" name="Payment"
												id="PayWithBank" value="PayWithBank"> <img alt=""
												src="./assest/img/danh-sach-ngan-hang.jpg"> <label
												class="form-check-label color-blue weight-600"
												for="PayWithBank"> Thanh toán bằng ngân hàng </label>
										</div>
									</div>
									<div class="form-check  mb-2">
										<div class="flex">
											<input class="form-check-input" type="radio" name="Payment"
												id="PayWithBank" value="PayWithBank"> <img alt=""
												src="./assest/img/ae87b957-f016-45c0-9c29-34b34a9b3262.webp">
											<label class="form-check-label color-blue weight-600"
												for="PayWithMomo"> Thanh toán bằng Momo </label>
										</div>
									</div>
								</div>
							</div>
						</fieldset>
						<button type="submit" class="btn btn-primary mt-3 btn-js">Tiếp
							theo >></button>
					</form>
				</div>

			</div>
			<!-- end center -->
			<div class="img-right">
				<img src="./assest/img/dsvn2.jpg" alt="Ảnh khuyến cáo" />
			</div>
		</div>
		<!-- end container -->
	</div>
	<div id="footer">
		<div class="center">
			<div class="bar"></div>
			<div class="footer-text">
				<p class="text-center text-color-black">Tổng công ty Đường sắt
					Việt Nam. Số 118 đường Lê Duẩn, Phường Cửa Nam, Quận Hoàn Kiếm,
					Thành phố Hà Nội, Việt Nam.</p>
				<p class="text-center">Giấy chứng nhận ĐKKD số 113642 theo QĐ
					thành lập số 973/QĐ-TTg ngày 25/06/2010 của Thủ tướng Chính phủ.</p>
				<p class="text-center">Mã số doanh nghiệp: 0100105052, đăng ký
					lần đầu ngày 26/07/2010, đăng ký thay đổi lần 4 ngày 27/06/2014 tại
					Sở KHĐT Thành phố Hà Nội</p>
			</div>
			<div class="footer-img flex">
				<a href="http://online.gov.vn/Home/WebDetails/69864"><img
					src="./assest/img/logoSaleNoti.png" alt="" /></a>
			</div>
		</div>
	</div>
	<script src="assest/js/payment.js"></script>
</body>
</html>
