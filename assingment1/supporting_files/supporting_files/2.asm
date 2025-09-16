    .data
a:
    7
    .text
main:
    load %x0, $a, %x3
    addi %x0, 1, %x4
    addi %x0, 2, %x5
    beq %x3, %x4, one
    beq %x3, %x5, two
    addi %x0, 65535, %x10
    addi %x0, 0, %x8
    store %x8, 0, %x10
    subi %x10, 1, %x10
    addi %x8, 1, %x8
    store %x8, 0, %x10
    subi %x10, 1, %x10
    subi %x3, 2, %x7 
    addi %x0, 0, %x11
    addi %x0, 1, %x12
    addi %x0, 0, %x15 
loop:
    beq %x11, %x7, endl
    addi %x11, 1, %x11
    add %x15, %x12, %x13
    store %x13, 0, %x10
    subi %x10, 1, %x10
    add %x0, %x12, %x15
    add %x0, %x13, %x12
    jmp loop
one:
    addi %x0, 65535, %x10
    addi %x0, 0, %x8
    store %x8, 0, %x10
    end
two:
    addi %x0, 65535, %x10
    addi %x0, 0, %x8
    store %x8, 0, %x10
    subi %x10, 1, %x10
    addi %x8, 1, %x8
    store %x8, 0, %x10
    end
endl:
    end