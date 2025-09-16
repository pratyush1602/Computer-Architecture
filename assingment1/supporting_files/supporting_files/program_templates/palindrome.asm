	.data
a:
	3
	.text
main:
	load %x0, $a, %x3
	load %x0, $a, %x6
	add %x0, %x0, %x4
loop:
	beq %x3, 0, check
	divi %x3, 10, %x3
	muli %x4, 10, %x4
	add %x4, %x31, %x4
	jmp loop
check:
	beq %x4, %x6, success
	subi %x0, 1, %x10
	end
success:
	addi %x0, 1, %x10
	end