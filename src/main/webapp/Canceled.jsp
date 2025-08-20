<%@page import="java.text.SimpleDateFormat"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<link rel="stylesheet" href="./assest/css/common.css" />
<link rel="stylesheet" href="./assest/css/TicketBookingInf.css" />
<link rel="stylesheet" href="./assest/css/Canceled.css" />
<title>Tổng công ty đường sắt Việt Nam</title>
<script src="./assest/js/index.js"></script>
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
<div>
	<%
	String BookingID = request.getAttribute("BookingID") + "";
	BookingID = (BookingID.equals("null")) ? "" : BookingID;

	String Email = request.getAttribute("Email") + "";
	Email = (Email.equals("null")) ? "" : Email;

	String phone = request.getAttribute("phone") + "";
	phone = (phone.equals("null")) ? "" : phone;

	String error = request.getAttribute("error") + "";
	error = (error.equals("null")) ? "" : error;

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
	%>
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
			<div class="center">
				<div class="search-inf-booking">
					<div class="title-search weight-600 ">trả vé trực tuyến</div>
					<div class="lable mb-3 color-blue">Trả vé trực tuyến chỉ áp
						dụng với trường hợp khách hàng đã thanh toán trực tuyến (qua cổng
						thanh toán, ví điện tử, app ngân hàng).</div>
					<div class="error mb-3"><%=error%></div>
					<form action="canceled">
						<div class="row mb-3">
							<label for="id-booking" class="col-3 weight-600 ">Mã đặt
								chỗ<span class="required">*</span>
							</label> <input id="id-booking" class="col-9" name="id-booking"
								type="text" required placeholder="Mã đặt chỗ khi đặt vé"
								value="<%=BookingID%>">

						</div>
						<div class="row mb-3">
							<!-- Code java -->
							<label class="col-3 weight-600 " for="email">Email<span
								class="required">*</span></label> <input id="email" class="col-9"
								name="email" type="email" required value="<%=Email%>"
								placeholder="Địa chỉ email khi đặt vé">

						</div>
						<div class="row mb-3">
							<label class="col-3 weight-600" for="phone">Điện thoại<span
								class="required">*</span></label>
							<!-- Format số điện thoại -->
							<input id="phone" class="col-9" name="phone" type="text" required
								value="<%=phone%>" placeholder="Số điện thoại khi đặt vé">

						</div>
						<div class="button col-8 ms-2 text-center">
							<button class="btn btn-primary  me-3" type="submit">Tra
								cứu</button>
						</div>
					</form>
				</div>
				<div class="note">
					<div class="center flex">
						<p>
							Chú ý:<br /> - Chính sách giá vé và quy định đổi trả của Công ty
							CPVTĐS Sài Gòn vui lòng bấm <b><a
								class="color-blue"
								href="https://saigonrailway.com.vn/quy-dinh-doi-tra-ve-626-25.html">vào
									đây</a></b><br /> - Chính sách giá vé và quy định đổi trả của Công ty
							CPVTĐS Hà Nội vui lòng bấm <b><a
								class="color-blue"
								href="https://www.vantaiduongsathanoi.vn/2023/10/17/chinh-sach-gia-ve-tau-thong-nhat-uu-dai-trong-dip-tet-nguyen-dan-giap-thin-2024/">vào
									đây</a></b><br />
						</p>
					</div>
				</div>
				<div class="download">
					<div class="center text-center">
						<div class="download-text">Tải ứng dụng</div>
						<div class="download-link">
							<a
								href="https://apps.apple.com/us/app/v%C3%A9-t%C3%A0u/id1515139705"><img
								src="./assest/img/appstore.png" alt="App Store" /></a>
							<a
								href="https://play.google.com/store/apps/details?id=com.tls.dsvn.muave2&pli=1"><img
								src="./assest/img/playstore.png" alt="" /></a>
						</div>
					</div>
				</div>
			</div>
			<div class="img-right">
				<img src="./assest/img/dsvn2.jpg" alt="Ảnh khuyến cáo" />
			</div>
		</div>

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
	</body>
</html>
