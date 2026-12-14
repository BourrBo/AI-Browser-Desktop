// FUN_140024eac @ 140024eac

char * FUN_140024eac(int param_1)

{
  int *piVar1;
  
  piVar1 = &DAT_140058660;
  do {
    if (*piVar1 == param_1) {
      return *(char **)(piVar1 + 2);
    }
    piVar1 = piVar1 + 4;
  } while (piVar1 != (int *)"success");
  return "unknown error";
}

