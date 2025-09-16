	.data
a:
	70
	80
	40
	20
	10
	30
	50
n:
	7
	.text
main:
	load %x0, $n, %x3
	addi %x0, 0, %x5
	addi %x0, 0, %x6
	addi %x0, 1, %x8
loop:
	beq %x3, %x6, endl
	beq %x8, %x3, change
	load %x5, $a, %x4
	load %x8, $a, %x7
	blt %x4, %x7, swap
	addi %x5, 1, %x5
	addi %x5, 1, %x8
	jmp loop
change:
	addi %x6, 1, %x6
	addi %x0, 0, %x5
	addi %x0, 1, %x8
	jmp loop
swap:
	store %x4, 0, %x8
	store %x7, 0, %x5
	addi %x5, 1, %x5
	addi %x5, 1, %x8
	jmp loop	
endl:
	end