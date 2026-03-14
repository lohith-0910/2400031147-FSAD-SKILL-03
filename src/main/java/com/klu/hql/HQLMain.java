
package com.klu.hql;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class HQLMain {

public static void main(String[] args){

Session session = HibernateUtil.getSessionFactory().openSession();
Transaction tx = session.beginTransaction();

session.persist(new Product("Laptop","Electronics",75000,10));
session.persist(new Product("Mouse","Electronics",800,50));
session.persist(new Product("Keyboard","Electronics",1200,30));
session.persist(new Product("Monitor","Electronics",15000,20));
session.persist(new Product("Chair","Furniture",5000,15));
session.persist(new Product("Table","Furniture",7000,5));
session.persist(new Product("Pen","Stationary",20,200));
session.persist(new Product("Notebook","Stationary",50,150));

tx.commit();

System.out.println("----Sort by price ASC----");
Query<Product> q1=session.createQuery("from Product order by price asc",Product.class);
q1.list().forEach(p->System.out.println(p.getName()+" "+p.getPrice()));

System.out.println("----Sort by price DESC----");
Query<Product> q2=session.createQuery("from Product order by price desc",Product.class);
q2.list().forEach(p->System.out.println(p.getName()+" "+p.getPrice()));

System.out.println("----Sort by quantity DESC----");
Query<Product> q3=session.createQuery("from Product order by quantity desc",Product.class);
q3.list().forEach(p->System.out.println(p.getName()+" "+p.getQuantity()));

System.out.println("----Pagination First 3----");
Query<Product> q4=session.createQuery("from Product",Product.class);
q4.setFirstResult(0);
q4.setMaxResults(3);
q4.list().forEach(p->System.out.println(p.getName()));

System.out.println("----Pagination Next 3----");
Query<Product> q5=session.createQuery("from Product",Product.class);
q5.setFirstResult(3);
q5.setMaxResults(3);
q5.list().forEach(p->System.out.println(p.getName()));

System.out.println("Total Products:");
Long count=(Long)session.createQuery("select count(*) from Product").uniqueResult();
System.out.println(count);

System.out.println("Products with quantity>0:");
Long count2=(Long)session.createQuery("select count(*) from Product where quantity>0").uniqueResult();
System.out.println(count2);

System.out.println("Min Price:");
Double min=(Double)session.createQuery("select min(price) from Product").uniqueResult();
System.out.println(min);

System.out.println("Max Price:");
Double max=(Double)session.createQuery("select max(price) from Product").uniqueResult();
System.out.println(max);

System.out.println("Group by description:");
List<Object[]> grp=session.createQuery("select description,count(*) from Product group by description").list();
for(Object[] row:grp){
System.out.println(row[0]+" "+row[1]);
}

System.out.println("Price between 1000 and 20000:");
Query<Product> range=session.createQuery("from Product where price between 1000 and 20000",Product.class);
range.list().forEach(p->System.out.println(p.getName()));

System.out.println("Name starts with M:");
session.createQuery("from Product where name like 'M%'",Product.class)
.list().forEach(p->System.out.println(p.getName()));

System.out.println("Name ends with r:");
session.createQuery("from Product where name like '%r'",Product.class)
.list().forEach(p->System.out.println(p.getName()));

System.out.println("Name contains 'top':");
session.createQuery("from Product where name like '%top%'",Product.class)
.list().forEach(p->System.out.println(p.getName()));

System.out.println("Name length 3:");
session.createQuery("from Product where length(name)=3",Product.class)
.list().forEach(p->System.out.println(p.getName()));

session.close();

System.out.println("HQL operations executed");
}
}
