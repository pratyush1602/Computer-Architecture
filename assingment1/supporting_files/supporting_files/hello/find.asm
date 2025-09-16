    .data
a:
    2
    4
    5
    12
    5
    6
    5
    5
b:
    5
c: 
    8
    .text
main:
    load %x0, $b, %x3
    load %x0, $c, %x7
    add %x0, %x0, %x4
    add %x0, %x0, %x6
    add %x0, %x0, %x11
loop:
    beq %x6, %x7, endl
    load %x4, $a, %x5
    addi %x6, 1, %x6
    beq %x5, %x3, success
    addi %x4, 1, %x4
    jmp loop
success:
    addi %x11, 1, %x11
    addi %x4, 1, %x4
    jmp loop
endl:
    end
