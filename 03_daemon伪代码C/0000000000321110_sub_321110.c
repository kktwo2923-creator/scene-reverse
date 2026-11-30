// sub_321110 at 0x321110, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_321110()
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
    stack_30 = x30;
    stack_8 = x29;
    sub_308180("sUVQtGv7VmpHPinPathHI9WPyCHJ7EIErSysFileEntsizeI9fkIJxL3BoostIk3micGIndJeU3Isc1nfBJIHtV4JJNcAn2hJPgDb38Jg2yn4gKDLHyATMap...", 4);
    if (x1 != 3) {
label_32116c:
        sub_2f58b0(x0, x1, 10, 0x20);
        if (x1 == 0) {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x0 = 0x64;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    } else {
        w4 = *(void*)(x0);
        x5 = 0x666f;
        if (w4 != w5) {
            goto label_32116c;
        } else {
            w4 = *(void*)(x0 + 2);
            if (w4 != 0x66) {
                goto label_32116c;
            } else {
                x0 = -1;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    }
}

