peca_1 = gets.split(" ")
codigo_peca_1 = peca_1[0].to_i
quantidade_peca_1 = peca_1[1].to_i
valor_peca_1 = peca_1[2].to_r

peca_2 = gets.split(" ")
codigo_peca_2 = peca_2[0].to_i
quantidade_peca_2 = peca_2[1].to_i
valor_peca_2 = peca_2[2].to_r

valor_pagar = (quantidade_peca_1 * valor_peca_1) + (quantidade_peca_2 * valor_peca_2)

puts "VALOR A PAGAR: R$ %0.02f" % valor_pagar.round(2)