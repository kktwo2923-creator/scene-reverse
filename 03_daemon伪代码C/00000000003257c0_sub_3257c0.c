// sub_3257c0 at 0x3257c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3257c0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_325880:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
    x0 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    stack_38 = x0;
    x1 = *(void*)(x0 + 8);
    if (x1 == 0) {
        sub_3254a0();
        x1 = stack_38;
        x2 = *(void*)(x1 + 8);
        x0 = x1;
        x1 = x2;
    }
    x2 = *(void*)(x1 + 16);
    if (x2 != 0) {
        x2 = x1;
label_32584c:
        x1 = *(void*)(x2 + 16);
        x1 -= 1;
        *(void*)(x2 + 16) = x1;
        if (x1 >= 0xfd /* unsigned */) {
            sub_36bea0(0xfd);
            goto label_325880;
        } else {
            x2 += 0x18;
            x0 = *(void*)(x2 + (x1 << 3));
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    } else {
        x1 = *(void*)(x0 + 8)[0]; x2 = *(void*)(x0 + 8)[1];
        *(void*)(x0 + 8)[0] = x2; *(void*)(x0 + 8)[1] = x1;
        x1 = *(void*)(x2 + 16);
        if (x1 != 0) {
            goto label_32584c;
        } else {
            x0 = sub_325f40(x0, x1, x2);
            if (x0 == 0) {
                x0 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                stack_18 = x0;
                sub_325e60(stack_20);
                x2 = stack_18;
                x1 = stack_38;
                *(void*)(x1 + 8) = x2;
                goto label_32584c;
            }
        }
    }
}

