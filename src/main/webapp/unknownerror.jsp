<%@ page language="java" 
		 contentType="text/html; charset=UTF-8"
    	 pageEncoding="UTF-8"%>
    	 
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Document</title>
        <style>
            :root {
                --primary-background: #121214;
			    --primary-text: #ededed;
			    --secondary-background: #1a1a1e;
			    --secondary-text: #9ba1a6;
			    --card-background: rgba(39, 39, 46, 0.85);
			    --card-border: rgba(255, 255, 255, 0.1);
            }

            body {
                background-color: var(--primary-background);
                color: var(--primary-text);
            }

            .card {
                background-color: var(--card-background);
			    border: 1px solid var(--card-border);
			    border-radius: 12px;
			    backdrop-filter: blur(12px);
			    padding: 24px;
			    margin: 20px;
            }

            .large-content {
                text-align: center; 
                margin-top: 150px; 
                font-size: 50px;
                padding: 50px;
            }
        </style>
    </head>

    <body>
        <div class="large-content card">
            <h1>想定外のエラー</h1>
            <hr>
            <%= request.getAttribute("message") %>
            <hr>
            <form action="<%= request.getContextPath() + "/input.jsp" %>" method="get">
            	<input type="submit" value="戻る">
            </form>
        </div>
    </body>
</html>
