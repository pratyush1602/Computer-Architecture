    .data
a: 
    6
    .text
main:
    load %x0, $a, %x3
    addi %x0, 0, %x9
    addi %x0, 1, %x4
    addi %x0, 2, %x5
    beq %x4, %x3, one
    beq %x5, %x3, two
    addi %x0, 12, %x12
    addi %x0, 0, %x10
    addi %x0, 1, %x11
    subi %x3, 2, %x8
    addi %x0, 65535, %x15
    store %x10, 0, %x15
    subi %x15, 1, %x15
    store %x11, 0, %x15
    subi %x15, 1, %x15  
loop:
    bgt %x4, %x8, endl
    add %x10, %x11, %x13
    store %x13, 0, %x15
    subi %x15, 1, %x15
    add %x0, %x11, %x10
    add %x0, %x13, %x11
    addi %x4, 1, %x4
    jmp loop
one:
    addi %x0, 0, %x21
    addi %x0, 65535, %x20
    store %x21, 0, %x20
    end
two:
    addi %x0, 0, %x22
    addi %x0, 65535, %x20
    store %x22, 0, %x20
    subi %x20, 1, %x20
    addi %x22, 1, %x22
    store %x22, 0, %x20
    end
endl:
    end