<!DOCTYPE html>
<%@page import="java.util.Calendar"%>
<html>
<head>
    <title>Simple Calculator</title>
    
    <script>
        function add(v){
            document.getElementById("display").value += v;
        }
        function calculate(){
            try {
                document.getElementById("display").value = eval(document.getElementById("display").value);
            } catch (e) {
                document.getElementById("display").value = "Error";
            }
        }
        function clearDisplay(){
            document.getElementById("display").value = "";
        }
    </script>
   
</head>
<body>
<% 
out.print(Calendar.getInstance().getTime().getHours()+":"+Calendar.getInstance().getTime().getMinutes()+":"+Calendar.getInstance().getTime().getSeconds());
%>
    <h2>Simple Calculator</h2>
    <input type="text" id="display" readonly><br>
 <button onclick="add('9')">9</button>
 <button onclick="add('8')">8</button>
 <button onclick="add('7')">7</button>
   <br>
   <button onclick="add('6')">6</button>
    <button onclick="add('5')">5</button>
     <button onclick="add('4')">4</button>
    <br>
    <button onclick="add('3')">3</button>
    <button onclick="add('2')">2</button>
    <button onclick="add('1')">1</button>
   <br>
    <button onclick="add('0')">0</button>
    <button onclick="add('.')">.</button>
    <button onclick="calculate()">=</button>
    <button onclick="add('+')">+</button>
    <button onclick="add('/')">/</button>
    <button onclick="add('-')">-</button>
    <button onclick="add('*')">*</button>
    <br><br>
    <button onclick="clearDisplay()">Clear</button>
</body>
</html>
