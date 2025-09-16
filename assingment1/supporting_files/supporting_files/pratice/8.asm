    .data
a:
    10
b:
    2
c:
    1
    .text
main:
    load %x0, $a, %x3
    load %x0, $b, %x4
    load %x0, $c, %x5
    addi %x0, 0, %x6
    addi %x0, 65535, %x10
loop:
    beq %x3, %x6, endl
    store %x4, 0, %x10
    subi %x10, 1, %x10
    add %x5, %x4, %x4
    addi %x6, 1, %x6
    jmp loop
endl:
    end