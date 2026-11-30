// sub_3331a0 at 0x3331a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3331a0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3331ec:
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            stack_30 = x30;
            stack_8 = x29;
            sub_332f40(stack_0, " Nameskipping Question Typeexit hook invoked exit\n\t(%d line(s) omitted)cannot parse value: %wJCond may_goto off: %dget t...", 0x15);
            x27 += 0x250;
            x3 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
            if (x3 == 0) {
label_3331e0:
                sub_364d90(x3);
                goto label_3331ec;
            } else {
                x3 = *(void*)(x3 + 8);
                goto label_3331e0;
            }
        }
    }
}

