<%@page import="Database.ChairDAO"%>
<%@page
	import="org.apache.catalina.authenticator.jaspic.CallbackHandlerImpl"%>
<%@page import="Database.RailCarDAO"%>
<%@page import="Model.BookingDetails"%>
<%@page import="Database.BookingDetailsDAO"%>
<%@page import="Model.ChairDetails"%>
<%@page import="Database.ChairDetailsDAO"%>
<%@page import="org.apache.jasper.tagplugins.jstl.core.ForEach"%>
<%@page import="Model.Compartment"%>
<%@page import="Database.CompartmentDAO"%>
<%@page import="Model.RailTripDetails"%>
<%@page import="Database.RailTripDetailsDAO"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="Model.Carriage"%>
<%@page import="Database.CarriageDAO"%>
<%@page import="Model.RailTrip"%>
<%@page import="java.util.ArrayList"%>
<%@page import="Database.RailTripDAO"%>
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
<link rel="stylesheet" href="./assest/css/buyTicket.css" />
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
	
	
	
	String departureStation = (String) session.getAttribute("departureStation") + "";
	departureStation = (departureStation.equals("null")) ? "" : departureStation;

	String destinationStation = (String) session.getAttribute("destinationStation") + "";
	destinationStation = (destinationStation.equals("null")) ? "" : destinationStation;

	String startDate = (String) session.getAttribute("startDate") + "";
	startDate = (startDate.equals("null")) ? "" : startDate;
	
	String startDateFormat = (String) session.getAttribute("startDateFormat") + "";
	startDateFormat = (startDateFormat.equals("null")) ? "" : startDateFormat;
	
	String tripID = (String) session.getAttribute("tripID") + "";
	tripID = (tripID.equals("null")) ? "" : tripID;
	
	String RailName = (String) session.getAttribute("RailName") + "";
	RailName = (RailName.equals("null")) ? "" : RailName;

 	String error_departure = request.getAttribute("error_DepartureStation")+"";
 	error_departure = (error_departure.equals("null"))?"":error_departure; 
 	
 	String error_destination = request.getAttribute("error_DestinationStation")+"";
 	error_destination = (error_destination.equals("null"))?"":error_destination; 
 	
	String error_RailwayRoute =  request.getAttribute("error_RailwayRoute") +"";
	error_RailwayRoute = (error_RailwayRoute.equals("null"))?"":error_RailwayRoute; 
	
	ArrayList<RailTripDetails> arrTrip = (ArrayList<RailTripDetails>) session.getAttribute("arrTrip");
	
	CarriageDAO caDAO = new CarriageDAO() ; 
	ArrayList<Carriage> carriage = new ArrayList<Carriage>();
	carriage = caDAO.selectAllByRailName(RailName);
	
	String carrID = (String) session.getAttribute("carrID") + "";
	carrID = (carrID.equals("null")) ? "" : carrID;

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
	
	Carriage caName = caDAO.selectById(new Carriage(carrID));
	
	CompartmentDAO cmd = new CompartmentDAO(); 
	ArrayList<Compartment> arrCom = cmd.selectCompNum(RailName, carrID);
	
	
	String TimeDep =(String) session.getAttribute("TimeDepart");
	RailCarDAO rcDAO = new RailCarDAO();   
	
	ChairDetailsDAO chairDAO = new ChairDetailsDAO();
	%>
	<style>
#<%=RailName%>
{
	background:#0091d4 !important;
}
#<%=carrID%>{
	background: #9bc21e !important;
}
<%
for (int i = 0 ; i <arrCom.size() -1 ; i++) { %> 
	#Compartment-<%=i+1%>
	{ 	border-right: 2px solid #385d8a;
		height: 100%;
		padding-right: 18px;
}
<%
}
%>
</style>
	<script src="./assest/js/index.js"></script>
	<!-- start header  -->
	<div id="header">
		<div class="center">
			<div class="header-img-logo">
				<img src=".//assest/img/LOGO_n.png"
					alt="Logo công ty đường sắt Việt Nam" />
			</div>
			<div class="header-date"><%=date %></div>
			<div class="clear"></div>
		</div>
	</div>
	<!-- end header-->
	<!-- start nav -->
	<nav id="navbar">
		<ul class="center">
			<li><a href="./index.jsp"><i
					class="fa-solid fa-house home-icon"></i></a></li>
			<li>|</li>
			<li><a href="./index.jsp">Tìm vé</a></li>
			<li>|</li>
			<li><a href="./searchTicket.jsp">Thông tin đặt chỗ</a></li>
			<li>|</li>
			<li><a href="./Canceled.jsp">Trả vé</a></li>
			<li>|</li>
			<li><a
				href="https://k.vnticketonline.vn/#/thongtinhanhtrinh/gadi">Giờ
					tàu - giờ vé</a></li>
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
				<div class="flex">
					<div class="content-train">
						<div class="lable">
							<b>Chiều đi:</b>
							<%="ngày " + startDateFormat + " từ " + departureStation + " đến " + destinationStation %>
						</div>
						<div class="train">
							<% RailCarDAO railCarDAO = new RailCarDAO(); 
							for (RailTripDetails railTripDetails : arrTrip) {
							%>
							<a
								href="do-select-railcar?TripID=<%=railTripDetails.getRailTrip().getTripID()%>&RailName=<%=railTripDetails.getRailCar().getRailName()%>&TimeDep=<%=railTripDetails.getRailTrip().getDeptTime()%>"
								class="train-item train-item-js"
								id="<%=railTripDetails.getRailCar().getRailName()%>">
								<p>
									<%=railTripDetails.getRailCar().getRailName()%></p>
								<div class="train-inf">
									<div>
										<b><span class="left">TG đi</span></b> <span class="right"
											id="time-departure-js"><%=railTripDetails.formatDate(railTripDetails.getRailTrip().getDeptDate()+"") + " " + railTripDetails.getRailTrip().getDeptTime()%></span>
									</div>
									<div>
										<b><span class="left">TG đến</span></b> <span class="right"><%=railTripDetails.formatDate(railTripDetails.getRailTrip().getArrDate()+"") + " " + railTripDetails.getRailTrip().getArrTime()%></span>
									</div>
									<div>
										<span class="left col-6">SL chỗ đặt</span> <span
											class="right col-6">SL chỗ trống</span>
									</div>
									<div>

										<b><span class="left  quantity chariSoldOut-js"><%=railCarDAO.chairSoldOut(tripID, railTripDetails.getRailCar().getRailName() ) %></span></b>
										<b><span class="right quantity chariEmpty-js"><%=railCarDAO.chairEmpty(tripID, railTripDetails.getRailCar().getRailName()) %>
										</span></b>
									</div>
								</div>
								<div class="circle circle-js flex">
									<div class="circle-item "></div>
									<div class="circle-item "></div>
								</div>
							</a>
							<%} %>

						</div>
						<div class="train-carriages">
							<div class="train-head">
								<img src="./assest/img/train2.png">
								<p class="text-center text-inf"><%=RailName %></p>
							</div>
							<%
							for (int i = 0; i < carriage.size(); i++) {
							%>
							<a id="<%=carriage.get(i).getCarrID() %>"
								class="train-carriage-item train-carriage-js"
								href="do-select-carrige?CarrID=<%=carriage.get(i).getCarrID()%>">
								<img src="./assest/img/trainCar2.png"
								title="<%= carriage.get(i).getCarrID()%>">
								<p class="text-center text-inf"
									id="text<%=carriage.get(i).getCarrID() %>"
									href="do-select-carrige?CarrID=<%=carriage.get(i).getCarrID()%>&SoToa = <%=i+1%>"><%=i + 1%></p>
							</a>
							<%
							}
							%>
						</div>
						<div class="slide-train">
							<div class="flex ">
								<div class="train-seat-title mb-2 getnumCarr-js">Toa số 1:</div>
								<%if(caName!=null){ %>
								<div class="train-seat-title"><%=caName.getServiceType() %></div>
								<%} %>


							</div>
							<!-- Bỏ khoang vô trước -->
							<div class="train-seat flex">
								<% for (Compartment compartment : arrCom){ %>
								<div id="Compartment-<%=compartment.getCompNum()%>"
									class="for<%=RailName%>">
									<p class="Comp-title text-center">
										Khoang <span class="compartmentNum -js"><%=compartment.getCompNum() %></span>
									</p>
									<div class="comp-seat">
										<%
									//Những ghế có ở toa đó, khoang đó, chuyến tàu đó
									ChairDetailsDAO chDAO = new ChairDetailsDAO(); 
									ArrayList<ChairDetails> arrChair = chDAO.selectAllByCarraige(tripID, RailName, compartment.getCompNum(), carrID);
									//Những vé đã bán ở toa đó, khoang đó, chuyến tàu đó 
									BookingDetailsDAO BdDAO = new BookingDetailsDAO(); 
									ArrayList<BookingDetails> arrBooking = BdDAO.selectTicketsSold(tripID, RailName, compartment.getCompNum(), carrID);
									
									for (ChairDetails chair : arrChair) { %>
										<div class="comp-seat-item"
											id="arrChairNum<%=chair.getChair().getChairNum() %>"
											title="Giá vé: <%=chair.formatMoney()%> Tầng: <%=chair.getFloorNum()%>"><%=chair.getChair().getChairNum()%></div>
										<%} %>
									</div>

								</div>

								<%} %>

							</div>
						</div>


					</div>
					<div class="content-ticket flex">
						<div class="ticket-cart">
							<div class="title color-blue weight-600">
								<i class="fa-solid fa-bars"></i>Giỏ vé
							</div>
							<!-- lấy danh sách những vé được chọn -->
							<!-- tên tàu, ga đi, ga đến, ngày đi, giờ đi, toa, chỗ  -->

							<form action='do-pay'
								class="ticket-selected border text-center flex" id="form-js">
								<p class="list-tickets weight-600"></p>

								<div id="input-js"></div>
								<div class="button text-center">
									<button class="btn-primary btn buy-ticket btn-js" type=submit>Mua
										vé</button>
								</div>
							</form>
						</div>
						<div class="informaition-journey">
							<div class="title color-blue weight-600">
								<i class="fa-solid fa-bars"></i>Thông tin hành trình
							</div>
							<form action="do-buy-ticket" class="border">
								<input hidden name="page" value="index">
								<div class="red"><%=error_RailwayRoute%></div>
								<div class="form-departure-station">
									<label for="departure-station">Ga đi</label> <input required
										type="text" name="departure-station" class="form-control"
										placeholder="Ga đi" value="<%=departureStation %>" />
									<div class="error"><%=error_departure %></div>
								</div>
								<div class="form-destination-station">
									<label for="destination-station">Ga đến</label> <input required
										type="text" name="destination-station" class="form-control"
										placeholder="Ga đến" value="<%=destinationStation %>" />

									<div class="error"><%=error_destination %></div>
								</div>

								<div class="form-start-date">
									<label for="start-date">Ngày đi</label> <input required
										type="date" name="start-date" class="form-control"
										min="<%=dateMin %>" placeholder="Ngày đi"
										value="<%=startDate%>" />
								</div>
								<div class="form-btn-submit button text-center">
									<button type="submit" class="btn btn-primary">Tìm kiếm
									</button>
								</div>
							</form>
						</div>
						<div class="social flex border text-center">
							<p class="weight-600">Kết nối với chúng tôi</p>
							<div>
								<a href="https://zalo.me/1400098068669393989"><img
									src="./assest/img/zalo.jpg" alt="" /></a> <a
									href="https://www.facebook.com/vetauduongsat"><img
									src="./assest/img/Danleech-Simple-Facebook.512.png" alt="" /></a>
								<a href="https://www.youtube.com/@vetauduongsat"><img
									src="./assest/img/Dakirby309-Simply-Styled-YouTube.256.png"
									alt="" /></a> <a href="http://hoivien.dsvn.vn/#/"><img
									src="./assest/img/Member.png" alt="" /></a>
							</div>
							<div class="banner-social">
								<a href="https://vr.com.vn/"><img
									src="./assest/img/banner-vr.com.vn.png" alt="" /></a>
							</div>
						</div>

						<div class="social flex border connect-company">
							<p class="weight-600">Kết nối với Cty VTHN</p>
							<div>
								<a href="https://www.facebook.com/congtyvantaiduongsathanoi"><img
									src="./assest/img/icon-ksg-facebook.png" alt="" /></a> <a
									href="https://www.vantaiduongsathanoi.vn/"><img
									src="./assest/img/icon-ksg-website.png" alt="" /></a> <a href="#"><img
									src="./assest/img/phone-hn.png" alt="phone" class="img-phone" /></a>
							</div>
						</div>

						<div class="social flex border connect-company">
							<p class="weight-600">Kết nối với Cty VTSG</p>
							<div>
								<a href="https://www.facebook.com/cpvtdssg"><img
									src="./assest/img/icon-ksg-facebook.png" alt="" /></a> <a
									href="https://saigonrailway.com.vn/"><img
									src="./assest/img/icon-ksg-website.png" alt="" /></a> <a href="#"><img
									src="./assest/img/phone-sg.png" alt="phone" class="img-phone" /></a>
							</div>
						</div>

						<div class="search-bill border text-center flex">
							<p class="weight-600">Tra cứu hóa đơn</p>
							<div>
								Để tra cứu hóa đơn điện tử, quý khách hàng vui lòng <b><a
									class="color-blue" href="#" onclick="viewIntrustion()">bấm
										vào đây</a></b>
							</div>
						</div>
					</div>
				</div>
				<div class="note">
					<div class="center flex">
						<p>
							Chú ý:<br /> - Chính sách giá vé và quy định đổi trả của Công ty
							CPVTĐS Sài Gòn vui lòng bấm <b><a class="color-blue"
								href="https://saigonrailway.com.vn/quy-dinh-doi-tra-ve-626-25.html">vào
									đây</a></b><br /> - Chính sách giá vé và quy định đổi trả của Công ty
							CPVTĐS Hà Nội vui lòng bấm <b><a class="color-blue"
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
								src="./assest/img/appstore.png" alt="App Store" /></a> <a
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
	<div class="flex" id="modal-instruction">
		<div class="modal-container">
			<h4>Hướng dẫn tra cứu hóa đơn điện tử</h4>
			<hr />
			<p class="modal-content">
				- Bắt đầu từ 0 giờ ngày 1/6/2016, đối với các vé bán tại các điểm
				bán vé thuộc Công ty VTĐS Hà Nội, Hipt sẽ xuất hóa đơn điện tử bán
				vé. Khách hàng tra cứu thông tin hóa đơn tại địa chỉ web site: <b><a
					class="color-blue" href="">http://hoadon.vtdshn.vn</a></b><br /> - Để
				tra cứu hóa đơn cho các vé bán của Công ty VTĐS Hà Nội từ 31/5/2016
				trở về trước, khách hàng vào web site: <b><a class="color-blue">http://hoadon.vantaiduongsathanoi.vn</a></b><br />

				- Đối với các vé bán tại các điểm bán vé thuộc Công ty VTĐS Sài Gòn,
				VNPT vẫn xuất hóa đơn điện tử bán vé như trước đây. Khách hàng tra
				cứu thông tin hóa đơn tại địa chỉ web site: <b><a
					class="color-blue">http://hoadon.duongsatsaigon.vn</a></b><br /> - Đối
				với các vé mua tại các điểm bán vé thuộc Công ty VTĐS Sài Gòn và trả
				vé tại các điểm bán vé thuộc Công ty VTĐS Hà Nội, khách hàng tra cứu
				hóa đơn gốc và hóa đơn điều chỉnh tại web site: <b><a
					class="color-blue">http://hoadon.duongsatsaigon.vn</a></b><br /> - Đối
				với các vé mua tại các điểm bán vé thuộc Công ty VTĐS Hà Nội và trả
				vé tại các điểm bán vé thuộc Công ty VTĐS Sài Gòn, khách hàng tra
				cứu hóa đơn gốc và hóa đơn điều chỉnh tại web site: <b><a
					class="color-blue">http://hoadon.vtdshn.vn</a></b><br />
			</p>
			<hr />
			<div class="button text-center ">
				<button class="btn btn-primary" onclick="cancelInstruction()">
					<i class="fa-regular fa-circle-xmark"></i>Đóng lại
				</button>
			</div>
		</div>
	</div>
	<div class="flex" id="modal-notify">
		<div class="modal-container">
			<h4>Thông báo</h4>
			<hr>
			<div class="modal-content">Chưa có vé nào trong giỏ vé.</div>
			<hr>
			<div class="button text-center">
				<button class="btn btn-primary" onclick="cancelNotify()">
					<i class="fa-regular fa-circle-xmark"></i>Đóng lại
				</button>
			</div>
		</div>
	</div>


	<script>
        // Lấy thẻ p theo id
        var paragraph = document.getElementById('text<%=carrID%>');
        var img = document.querySelector('#<%=carrID%> img');
  
      getnumCarr = document.querySelector(".getnumCarr-js");
      
      
     getnumCarr.innerHTML = 'Toa số: ' + paragraph.innerHTML; 
     img.addEventListener("click", function() {
    	
    	 getnumCarr.innerHTML ='Toa số: ' + numCarr
       
    });
      
     paragraph.addEventListener("click", function() {
    	
    	 getnumCarr.innerHTML('Toa số: ' + numCarr)
       
    });
     
     var compartmentLast = document.getElementById("Compartment-<%=arrCom.size()%>")
    	compartmentLast.style = "border: none"
   //Vé nào đã bán thì tô đỏ		
	    <%for (Compartment compartment : arrCom){
			ChairDetailsDAO chDAO = new ChairDetailsDAO(); 
			ArrayList<ChairDetails> arrChair = chDAO.selectAllByCarraige(tripID, RailName, compartment.getCompNum(), carrID);
			//Những vé đã bán ở toa đó, khoang đó, chuyến tàu đó 
			BookingDetailsDAO BdDAO = new BookingDetailsDAO(); 
			ArrayList<BookingDetails> arrBooking = BdDAO.selectTicketsSold(tripID, RailName, compartment.getCompNum(), carrID);
						
			for (ChairDetails chair : arrChair) {
				for(BookingDetails bookingD : arrBooking ){
					if(chair.getChair().getChairNum() == bookingD.getChair().getChairNum()
				    	&& chair.getCompartment().getCompNum() == bookingD.getCompartment().getCompNum()){%>
				      		var getTicketSoldOut = document.querySelector('#Compartment-<%=compartment.getCompNum()%> #arrChairNum<%=chair.getChair().getChairNum() %>')
				      		getTicketSoldOut.classList.add('sold-out')	
				      <%}
					}
				}
			}  %>	
			var form = document.getElementById("form-js")
			var p = form.querySelector('.list-tickets')	
	  		p.innerHTML = 'Chưa có vé'
			
			//xử lý sự kiện click vào thẻ vé 
			  <%for (Compartment compartment : arrCom){%>
				var getTickes_container = document.querySelector('#Compartment-<%=compartment.getCompNum()%>' );
				var getChairNum = getTickes_container.querySelectorAll('.comp-seat-item')
			
				var inputContainer = document.getElementById("input-js")
				var timeDeparture = document.getElementById("time-departure-js"); 
				var timeDepartureValue = timeDeparture.innerHTML
			
				var input = inputContainer.querySelector("textarea")
			  	var form = document.getElementById("form-js")	
				
				getChairNum.forEach(function(chair){
				chair.addEventListener("click", function() {
				    if(!chair.classList.contains("green")){
				    		var titleChair = chair.title
				    	
							chair.classList.add("green")
							var input = document.createElement("textarea");
							input.classList.add("font-size-12");
							input.row = 2 
							input.cols = 10 
							input.setAttribute("readonly", true);
							input.name = 'information'
							input.value  = '<%=RailName + " " + departureStation + "-" + destinationStation + " " +startDateFormat + " " + TimeDep%>' +  ' Toa: ' +  paragraph.innerHTML +  ' Khoang: ' +  '<%=compartment.getCompNum()%> Ghế số: ' +  chair.innerHTML
					        inputContainer.insertAdjacentElement('afterend', input)
					    	
					        
					        //theme input gía tiền ẩn 
					        var inputHidden = document.createElement("input");
							inputHidden.name = 'price'
							
							inputHidden.value =  titleChair
							inputHidden.style.display = 'none'
							 inputContainer.insertAdjacentElement('afterend', inputHidden)
						}
				    else{
				    	var input = form.querySelector("textarea")
						chair.classList.remove("green")
						form.removeChild(input)
					}
				    var inputItem = form.querySelectorAll("textarea")
			    	console.log(inputItem.length)
			    	if(inputItem.length == 0){
			    		p.innerHTML = 'Chưa có vé'
			    		form.addEventListener("submit", function(event) {
			    	            event.preventDefault();
			    	        });
			    	}else {
			    		var button = form.querySelector(".btn-js")
			    		p.innerHTML = ' '
			    		button.addEventListener("submit", function(event) {
		    	           form.submit()
		    	        });
			    	}
					});
				})
				<%}  %>	
			
				</script>
	<script src="./assest/js/index.js"></script>
	<script src="./assest/js/buyTicket.js"></script>
</body>

</html>
