// sub_338d40 at 0x338d40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_338d40()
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
    stack_20 = x30;
    stack_8 = x29;
    x0 = 1;
    x1 += 0x5b9;
    *(uint64_t*)0x6e55b9 = w0;
    x1 = *(uint64_t*)0x6e60b4;
    if (w1 > 0) {
        x0 = 0x3e8;
        sub_36c560(w0);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x1 = xzr;
        while (true) {
            if (x1 >= 5) {
                break;
            } else {
                stack_10 = x1;
                x1 = 0x7fffffff;
                *(uint64_t*)0x6bd68c = w1;
                x1 += 0x688;
                x0 = sub_3446f0(w0);
                if (((w0 >> 0) & 1) != 0) {
                    x0 = 0x3e8;
                    sub_36c560(w0);
                    x0 = stack_10;
                    x1 = x0 + 1;
                    x0 = 1;
                    continue;
                } else {
                    break;
                }
                break;
            }
            break;
        }
        x0 = 0x3e8;
        sub_36c560(w0);
        sub_3446f0();
        x0 = 0x3e8;
        sub_36c560(w0);
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

