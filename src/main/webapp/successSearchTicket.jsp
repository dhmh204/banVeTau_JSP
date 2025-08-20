<%@page import="java.text.SimpleDateFormat"%>
<%@page import="Model.BookingDetails"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<link rel="stylesheet" href="./assest/css/successBooking.css" />
<link rel="stylesheet" href="./assest/css/common.css" />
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
<body>
	<%
	ArrayList<BookingDetails> arrBookingDetails =(ArrayList<BookingDetails> ) session.getAttribute("arr");
	java.util.Date currentDate = new java.util.Date();
	SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
	String formattedDate = dateFormat.format(currentDate);
	
	String[] arr = formattedDate.split("/");
	String year =arr[2];
	String month = arr[1]; 
	String day = arr[0]; 
	int dayOfWeek = currentDate.getDay(); 
	String[] weekdays = new String[] { "Chủ Nhật", "Thứ Hai", "Thứ Ba", "Thứ Tư", "Thứ Năm", "Thứ Sáu", "Thứ Bảy" };
	String dayOfWeekName = weekdays[dayOfWeek];

	String date = dayOfWeekName + ", ngày " + day + ", tháng " + month + ", năm " +year; 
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
			<!-- start center -->
			<div class="center">
				<div class="lable weight-600">THÔNG TIN ĐẶT CHỖ</div>
				<div>
					<div>
						<table class="table table-bordered table-striped">
							<thead>
								<tr>
									<th scope="col">Họ tên</th>
									<th scope="col">Ga đi</th>
									<th scope="col">Ga đến</th>
									<th scope="col">Ngày đi</th>
									<th scope="col">Tên tàu</th>
									<th scope="col">Toa tàu</th>
									<th scope="col">Khoang</th>
									<th scope="col">Ghế</th>
								</tr>
							</thead>
							<tbody>
								<%for (BookingDetails b:arrBookingDetails) {%>
								<tr>
									<td scope="row"><%=b.getBooking().getCust().getCustName() %></td>
									<td><%=b.getBooking().getRailTrip().getRailwayRoute().getDepartureStation().getDeptAddress() %></td>
									<td><%=b.getBooking().getRailTrip().getRailwayRoute().getArrivalStation().getArrAddress() %></td>
									<td><%= b.getBooking().getRailTrip().formatDeptDate() %></td>
									<td><%=b.getRailCar().getRailName() %></td>
									<td><%= b.getCarriage().getCarrID() %></td>
									<td><%=b.getCompartment().getCompNum() %></td>
									<td><%= b.getChair().getChairNum() %></td>
								</tr>
								<%} %>
							</tbody>
						</table>
					</div>
					<div class="text-center"><a type="button" href="index.jsp" class="btn btn-primary mt-2">Quay
						về trang chủ</a></div>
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
</html>