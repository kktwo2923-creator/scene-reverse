// sub_35be80 at 0x35be80, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35be80()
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
    x0 = sub_367bd0(x0);
    if (x0 == 0) {
        x0 = stack_28;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        w2 = *(void*)(x0 + 0x2b);
        if (w2 > 7 /* unsigned */) {
            x2 = x0 + 0x2b;
            x3 = *(void*)(x1 + 0x140);
            w4 = *(void*)(x0 + 0x1c);
            __asm("ubfiz x4, x4, #0x2, #0x20");
            x4 += 0x1d;
            w2 = *(void*)(x2 + x4);
            x4 = x2;
            x3 += x4;
            wzr = w2 + 1;
            __asm("cset x2, eq");
            x2 -= 1;
            x2 = x3 & x2;
        } else {
            x2 = xzr;
        }
        if (x2 == 0) {
            x0 = stack_28;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            w2 = *(void*)(x2);
            sub_351f50(x1, x2);
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
}

