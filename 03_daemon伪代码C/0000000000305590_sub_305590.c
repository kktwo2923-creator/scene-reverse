// sub_305590 at 0x305590, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_305590()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_50 = x30;
    stack_8 = x29;
    x0 += 0xec0;
    x1 = 0x11000;
    sub_2fb170(x0, x1, x1);
    if (x3 != 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x3 = *(uint64_t*)0x6e70a8;
        if (w3 > 0) {
            *(uint64_t*)0x6e6b10 = x0;
            x27 += 0xb18;
            *(void*)(x27)[0] = x1; *(void*)(x27)[1] = x2;
            x0 = 1;
            *(uint64_t*)0x6e65ae = w0;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x0 = sub_332270(x0, x1, x2);
            x0 = sub_3056f0(w0, stack_30, stack_40, stack_38);
            x1 = stack_2c;
            if (w0 != w1) {
                x3 = 1;
                *(uint64_t*)0x6e65af = w3;
            }
            sub_2fb0b0(stack_30, stack_40, stack_38);
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
}

