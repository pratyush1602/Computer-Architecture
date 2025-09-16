	.data
a:
	99
	.text
main:
	load %x0, $a, %x3
	addi %x0, 2, %x5
	addi %x0, 1, %x6
	beq %x3, %x6, endl
	beq %x3, %x5, success
loop:
	div %x3, %x5, %x4
	beq %x31, 0, endl
	addi %x5, 1, %x5
	beq %x5, %x3, success
	jmp loop
endl:
	subi %x0, 1, %x10
	end
success:
	addi %x0, 1, %x10
	end