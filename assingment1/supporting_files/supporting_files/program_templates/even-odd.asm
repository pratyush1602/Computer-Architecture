	.data
a:
	1
	.text
main:
	load %x0, $a, %x6
	addi %x0, 2, %x3
	div %x6, %x3, %x4
	muli %x4, 2,  %x8
	beq %x8, %x6, success
	addi %x0, 1, %x10
	end
success:
	subi %x0, 1, %x10
	end 