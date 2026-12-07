package com.sevenow.fulfillment.domain;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import javax.persistence.QueryHint;
import java.util.List;

public interface OrderRepository extends CrudRepository<Order, Long> {

  // Loads line items in the same statement instead of one select per order.
  // passDistinctThrough=false keeps DISTINCT out of the SQL so identical line item rows are not collapsed.
  @Query("select distinct o from Order o left join fetch o.orderLineItems.lineItems where o.customerId = :customerId")
  @QueryHints(@QueryHint(name = "hibernate.query.passDistinctThrough", value = "false"))
  List<Order> findAllByCustomerId(@Param("customerId") Long customerId);
}
