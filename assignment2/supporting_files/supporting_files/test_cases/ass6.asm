	.data
a:
	10
b:
	20
	.text
main:
	load %x0, $a, %x4
    load %x0, $a, %x5
loop:
    bne %x4, %x5, main
    end