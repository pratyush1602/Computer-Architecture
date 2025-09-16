    .data
a:
    -2
    5
    6
    8
    3
    -4
    0
b:
    7
    .text
main:
    load %x0, $b, %x3
    addi %x0, 0, %x4
    addi %x0, 0, %x25
    addi %x0, 0, %x9
loop:
    beq %x9, %x3, endl
    load %x4, $a, $x6
    addi %x4, 1, %x4
    bgt %x6, 0, run
    addi %x9, 1, %x9
    jmp loop
run:
    divi %x6, 2, %x7
    beq %x31, 0, done
    addi %x9, 1, %x9
    jmp loop
done:
    addi %x25, 1, %x25
    addi %x9, 1, %x9
    jmp loop
endl:
    end