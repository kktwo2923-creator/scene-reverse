// sub_325ba0 at 0x325ba0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_325ba0(int64_t x0)
{
    x1 = *(void*)(x0 + 8);
    if (x1 == 0) {
label_325bcc:
        w1 = *(void*)(x0 + 0x18)[0]; w2 = *(void*)(x0 + 0x18)[1];
        if (w1 != w2) {
            x0 = xzr;
        } else {
            x1 = x0 + 0x830;
            x1 = *(void*)(x1);
            while (true) {
                if (x1 == 0) {
                    break;
                } else {
                    x2 = x1 + 0x20;
                    x3 = x1 + 0x24;
                    w2 = *(void*)(x2);
                    w3 = *(void*)(x3);
                    if (w3 == w2) {
                        x2 = x1 + 0x18;
                        x1 = *(void*)(x2);
                        continue;
                    } else {
                        break;
                    }
                    break;
                }
                break;
            }
            __asm("cset x1, ne");
            x0 = x1 ^ 1;
        }
    } else {
        x1 = *(void*)(x1 + 16);
        if (x1 != 0) {
            x0 = xzr;
        } else {
            x1 = *(void*)(x0 + 16);
            x1 = *(void*)(x1 + 16);
            if (x1 == 0) {
                goto label_325bcc;
            } else {
                x0 = xzr;
            }
        }
    }
    return x0;
}

