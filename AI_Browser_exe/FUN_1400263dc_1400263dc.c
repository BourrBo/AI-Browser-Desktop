// FUN_1400263dc @ 1400263dc

void FUN_1400263dc(PVOID param_1)

{
  PVOID pvVar1;
  
  if (DAT_140071330 != 0) {
    pvVar1 = EncodePointer(param_1);
    DAT_140071330 = DAT_140071330 + -1;
    *(PVOID *)(&DAT_140073240 + DAT_140071330 * 8) = pvVar1;
    return;
  }
                    /* WARNING: Subroutine does not return */
  FUN_14003c6dc();
}

