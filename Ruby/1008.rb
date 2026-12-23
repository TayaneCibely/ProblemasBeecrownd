NUMBER = gets.to_i
hora = gets.to_i
valor_hora = gets.to_r

SALARY = hora*valor_hora;

puts "NUMBER = #{NUMBER}"
puts "SALARY = U$ %0.02f" % SALARY.round(2)
