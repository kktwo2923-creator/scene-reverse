// sub_318ec0 at 0x318ec0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_318ec0()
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
    if (x0 == 0) {
label_318eec:
        x1 += 0x820;
        x1 = *(uint64_t*)0x6bb820;
        if (x1 != 0) {
            x0 = 1;
        } else {
            x1 += 0xa98;
            w1 = *(uint64_t*)0x6bba98;
            x2 += 0xa9c;
            w2 = *(uint64_t*)0x6bba9c;
            if (w2 > w1 /* unsigned */) {
                x0 = 1;
            } else {
                x27 += 0x9d8;
                x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
                x0 = xzr;
                while (true) {
                    if (x0 >= x2) {
                        break;
                    } else {
                        x3 = x1 + (x0 << 2);
                        w3 = *(void*)(x3);
                        if (w3 == 0) {
                            x0 += 1;
                            continue;
                        } else {
                            break;
                        }
                        break;
                    }
                    break;
                }
                if (/* Ge */ flags) {
                    x0 = xzr;
                } else {
                    x0 = 1;
                }
            }
        }
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x1 = 0x1258;
        x0 += x1;
        x0 = sub_325ba0();
        if (((w0 >> 0) & 1) == 0) {
            x0 = 1;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            goto label_318eec;
        }
    }
}

