name = gets.chomp
salary = gets.to_r
sales = gets.to_r
SALARY_END = salary + (sales * 0.15)

puts "TOTAL = R$ %0.02f" % SALARY_END.round(2)
