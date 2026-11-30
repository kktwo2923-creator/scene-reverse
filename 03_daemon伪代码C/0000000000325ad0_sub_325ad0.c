// sub_325ad0 at 0x325ad0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_325ad0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    x1 = *(void*)(x0 + 8);
    if (x1 == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_28 = x0;
        x2 = *(void*)(x0 + 16);
        x3 = *(void*)(x2 + 16);
        if (x3 != 0) {
            sub_325ed0(x2);
            x1 = 1;
            x2 = stack_28;
            x0 = sub_325c40(x0, w1);
            x1 = stack_28;
            *(void*)(x1 + 16) = x0;
            x2 = 1;
label_325b58:
            w0 = *(uint64_t*)0x6e5600;
            if (w0 == 1) {
                *(void*)(x1 + 0x851) = w2;
            }
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x2 = *(void*)(x1 + 16);
            if (x2 <= 4) {
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x0 = sub_325fb0(x1);
                x1 = stack_28;
                *(void*)(x1 + 8) = x0;
                x2 = 1;
                *(void*)(x1 + 0x850) = w2;
                goto label_325b58;
            }
        }
    }
}

