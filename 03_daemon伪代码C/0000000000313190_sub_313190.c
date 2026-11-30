// sub_313190 at 0x313190, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_313190()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31323c:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x6 = *(uint64_t*)0x6e70f0;
    if (w6 > 0) {
        sub_304080(x0, x1, 3, 0x32, -1, xzr);
        if (x1 == 12) {
label_313228:
            sub_365130("", 0x16);
            goto label_31323c;
        } else {
            x4 = stack_38;
            if (x0 != x4) {
label_313218:
                sub_365130("me offset base pointer out of rangeruntime: type offset base pointer out of rangeruntime: text offset base pointer out o...", 0x2c);
                goto label_313228;
            } else {
                if (x1 != 0) {
                    goto label_313218;
                } else {
                    sub_34af40(x0, stack_40, "E5GrsUVQtGv7VmpHPinPathHI9WPyCHJ7EIErSysFileEntsizeI9fkIJxL3BoostIk3micGIndJeU3Isc1nfBJIHtV4JJNcAn2hJPgDb38Jg2yn4gKDLHyA...", 4);
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            }
        }
    } else {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

