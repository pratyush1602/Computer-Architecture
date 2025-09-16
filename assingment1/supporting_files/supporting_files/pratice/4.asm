    .data
a:
    3
d: 
    1
b:
    10
    .text
main:
    load %x0, $b, %x3
    load %x0, $a, %x4
    load %x0, $d, %x5
    addi %x0, 0, %x6
loop:
    beq %x3, %x6, endl
    
endl:
    end