-- T1 - cust (id, name)
-- T2 - Msg  (msg_id, cust_id, status- PASS/FAIL)


-- // dheeraj, total_no_of_pass (4) 
-- // case rohit - 0 if no msg

-- //Q1 -
select c.name, m.status from cust c left join msg m on c.id = m.cust_id;

select c.name, m.status from cust c left join msg m 
on c.id = m.cust_id where m.status = "PASS";

select c.name, count(m.status) as status_count from cust c left join msg m 
on c.id = m.cust_id where m.status = "PASS";



RAG 


//whispher AI 
// gemni 
// 




//A. Employees with department details (OneToOne)

