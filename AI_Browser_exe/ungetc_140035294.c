// ungetc @ 140035294

/* Library Function - Single Match
    ungetc
   
   Libraries: Visual Studio 2017 Release, Visual Studio 2019 Release */

int __cdecl ungetc(int _Ch,FILE *_File)

{
  uint uVar1;
  ulong *puVar2;
  
  if (_File == (FILE *)0x0) {
    puVar2 = __doserrno();
    *puVar2 = 0x16;
    FUN_14002d030();
    uVar1 = 0xffffffff;
  }
  else {
    FUN_1400339e4((longlong)_File);
    uVar1 = FUN_140035174(_Ch,_File);
    FUN_1400339f0((longlong)_File);
  }
  return uVar1;
}

