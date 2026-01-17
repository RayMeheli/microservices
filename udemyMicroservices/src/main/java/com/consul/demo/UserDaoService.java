package com.consul.demo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import org.springframework.stereotype.Component;

@Component
public class UserDaoService {
	// JPA/Hibernate > Database
	// UserDaoService > Static List
	private static int usercount=0;

	private static List<User> users = new ArrayList<>();

	static {
		users.add(new User(usercount++,"Adam",LocalDate.now().minusYears(30)));
		users.add(new User(usercount++,"Eve",LocalDate.now().minusYears(25)));
		users.add(new User(usercount++,"Jim",LocalDate.now().minusYears(20)));
	}

	public List<User> findAll() {
		return users;
	}

	//	public User findOne(int id) {
	//		// TODO Auto-generated method stub
	//		Predicate<? super User> predicate=user -> user.getId().equals(id);
	//		return ( User.stream().filter(predicate).findFirst());
	//	}

	public User save(User user) {
		user.setId(usercount++);
		users.add(user);
		return user;
	}
	public User findOne(int id) {
		Predicate<? super User> predicate = user -> user.getId().equals(id);
		return users.stream().filter(predicate).findFirst().orElse(null);
	}
	public void deleteById(int id) {
		Predicate<? super User> predicate = user -> user.getId().equals(id);
		users.removeIf(predicate);
	}
	//public User findOne(int id) {

}