    .data
a:
    18
    .text
main:
    load %x0, $a, %x3
    addi %x0, 2, %x4
    addi %x0, 1, %x5
    beq %x3, %x4, prim
    beq %x3, %x5, prim
loop:
    div %x3, %x4, %x6
    beq %x31, 0, comp
    addi %x4, 1, %x4
    beq %x4, %x3, prim
    jmp loop
comp:
    subi %x0, 1, %x10
    end
prim:
    addi %x0, 1, %x10
    end