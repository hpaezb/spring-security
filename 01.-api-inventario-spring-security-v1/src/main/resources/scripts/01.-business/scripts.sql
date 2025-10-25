CREATE TABLE LIBRO(
    ID NUMERIC(4) NOT NULL PRIMARY KEY,
    TITULO VARCHAR(260) NOT NULL,
    RESUMEN VARCHAR(4000) NOT NULL,
    NRO_PAGINAS NUMERIC(3) NOT NULL
);

alter table libro
add estado char(1) default '1';

CREATE SEQUENCE SEQ_LIBRO
START WITH 4;



INSERT INTO LIBRO(ID,TITULO,RESUMEN,NRO_PAGINAS) VALUES(SEQ_LIBRO.NEXTVAL, ' AI-Assisted Programming',
'Get practical advice on how to leverage AI development..',250);

INSERT INTO LIBRO(ID,TITULO,RESUMEN,NRO_PAGINAS) VALUES(SEQ_LIBRO.NEXTVAL, ' Learning Java : an introduction to real-world programming with Java',
' Ideal for working programmers new to Java, this best-selling book guides you through the language features and APIs of Java 21. Through fu..',800);



SELECT ID,TITULO,RESUMEN,NRO_PAGINAS FROM LIBRO;





create or replace PACKAGE PKG_LIBRO AS 

 PROCEDURE USP_LIST_X_TITULO(
         P_CURSOR  OUT SYS_REFCURSOR,
         P_TITULO  IN  LIBRO.TITULO%tYPE
   );

END PKG_LIBRO;
create or replace PACKAGE BODY PKG_LIBRO AS

  PROCEDURE USP_LIST_X_TITULO(
         P_CURSOR  OUT SYS_REFCURSOR,
         P_TITULO  IN  LIBRO.TITULO%tYPE
   ) AS
  BEGIN
     OPEN P_CURSOR
        FOR
    SELECT
        ID,
        UPPER(TITULO) AS TITULO,
        RESUMEN,
        NRO_PAGINAS
    FROM 
        LIBRO
    WHERE
        UPPER(TITULO) LIKE '%'||UPPER(P_TITULO)||'%';
        -- AND ESTADO='1';
  END USP_LIST_X_TITULO;

END PKG_LIBRO;