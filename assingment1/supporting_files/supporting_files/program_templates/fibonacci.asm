	.data
n:
	7
	.text
main:
	load %x0, $n, %x8
	addi %x0, 1, %x9
	subi %x8, 2, %x8
	addi %x0, 0, %x3
	addi %x0, 1, %x4
	addi %x0, 65535, %x7
	store %x3, 0, %x7
	subi %x7, 1, %x7
	store %x4, 0, %x7
loop:
	bgt %x9, %x8, endl
	subi %x7, 1, %x7
	add %x3, %x4, %x5
	store %x5, 0, %x7 
	add %x0, %x4, %x3
	add %x0, %x5, %x4
	addi %x9, 1, %x9
	jmp loop
endl:
	end