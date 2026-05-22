<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title><%= PAGE_TITLE %></title>
    <link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/css/style.css">
</head>
<body>
    <header>Gestion des utilisateurs</header>
    <nav>
        <ul>
            <li><a href="<%= request.getContextPath() %>/List">Lister</a></li>
            <li><a href="<%= request.getContextPath() %>/Add">Ajouter</a></li>
        </ul>
    </nav>
