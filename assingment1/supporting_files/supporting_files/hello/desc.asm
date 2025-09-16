    .data
a:
    70
	80
	40
	20
	10
	30
	50
b: 
    7
    .text
main:
    load %x0, $b, %x4
    addi %x0, 0, %x5
    addi %x0, 0, %x6
    addi %x0, 0, %x7
    addi %x0, 1, %x8
loop:
    beq %x4, %x5, endl
    beq %x8, %x4, change
    load %x7, $a, %x10
    load %x8, $a, %x11
    bgt %x10, %x11, swap
    addi %x7, 1, %x7
    addi %x8, 1, %x8
    jmp loop
change:
    addi %x5, 1, %x5
    addi %x0, 0, %x7
    addi %x7, 1, %x8
    jmp loop
swap:
    store %x11, 0, %x7
    store %x10, 0, %x8
    addi %x7, 1, %x7
    addi %x8, 1, %x8
    jmp loop
endl:
    load %x0, $a, %x25
    end