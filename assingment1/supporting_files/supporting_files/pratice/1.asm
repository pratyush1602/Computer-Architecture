    .data
a:
    2
    4
    5
    9
    6
    8
    8
    4
b:
    8
    .text
main:
    load %x0, $b, %x5
    addi %x0, 0, %x6
    addi %x0, 0, %x7
loop:
    beq %x6, %x5, exam
    load %x6, $a, %x3
    divi %x3, 2, %x8
    beq %x31, 0, plus
    addi %x6, 1, %x6
    jmp loop
plus:
    addi %x7, 1, %x7
    addi %x6, 1, %x6
    jmp loop
exam:
    end