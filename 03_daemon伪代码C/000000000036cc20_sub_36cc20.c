// sub_36cc20 at 0x36cc20, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_36cc20()
{
    x0 = stack_8;
    x1 = stack_10;
    x10 = stack_18;
    x11 = stack_20;
    x12 = stack_28;
    *(void*)(x1 - 8) = x10;
    *(void*)(x1 - 16) = x11;
    *(void*)(x1 - 0x18) = x12;
    x10 = 0x4d2;
    *(void*)(x1 - 0x20) = x10;
    x8 = 0xdc;
    __asm("svc #0x0");
    if (x0 == xzr) {
        x10 = stack_20;
        x0 = 0x4d2;
        if (x10 == x0) {
label_36cc78:
            x8 = 0xb2;
            __asm("svc #0x0");
            x12 = stack_18;
            x11 = stack_10;
            x10 = stack_8;
            if (x10 == 0) {
label_36cca8:
                (*x0)(x12);
                w0 = 0x6f;
                while (true) {
                    x8 = 0x5d;
                    __asm("svc #0x0");
                }
            } else {
                if (x11 == 0) {
                    goto label_36cca8;
                } else {
                    *(void*)(x10 + 0x40) = x0;
                    *(void*)(x11 + 0x30) = x10;
                    x28 = x11;
                    goto label_36cca8;
                }
            }
        } else {
            x0 = xzr;
            *(void*)(x0) = x0;
            goto label_36cc78;
        }
    }
    stack_30 = w0;
    return w0;
}

